import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';
import { vi } from 'vitest';
import { Connection } from '../connection/connection';
import { Chat } from './chat';

describe('Chat', () => {
  let component: Chat;
  let fixture: ComponentFixture<Chat>;
  let connection: {
    getMessages: ReturnType<typeof vi.fn>;
    postMessage: ReturnType<typeof vi.fn>;
  };

  beforeEach(async () => {
    connection = {
      getMessages: vi.fn().mockReturnValue(of({ turns: [] })),
      postMessage: vi.fn(),
    };

    await TestBed.configureTestingModule({
      imports: [Chat],
      providers: [{ provide: Connection, useValue: connection }],
    }).compileComponents();

    fixture = TestBed.createComponent(Chat);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('updates the selected model from the model selector', () => {
    const selector: HTMLSelectElement = fixture.nativeElement.querySelector('#model');
    selector.value = 'openai/gpt-oss-20b';
    selector.dispatchEvent(new Event('change'));

    expect(component.model).toBe('openai/gpt-oss-20b');
  });

  it('appends the posted message and response without reloading messages', () => {
    connection.postMessage.mockReturnValue(of({
      userId: 1,
      messageId: 26,
      id: 12,
      model: 'gemini-3.1-flash-lite',
      content: 'Generated response',
    }));
    component.message = '  Hello backend  ';

    component.onSendMessage();

    expect(connection.postMessage).toHaveBeenCalledWith('Hello backend', 'local');
    expect(connection.getMessages).not.toHaveBeenCalled();
    expect(component.turns()).toEqual([{
      message: expect.objectContaining({ id: 26, content: 'Hello backend' }),
      response: {
        id: 12,
        content: 'Generated response',
        model: 'gemini-3.1-flash-lite',
      },
    }]);
    expect(component.message).toBe('');
    expect(component.pending()).toBe(false);
  });

  it('displays the message date and response model', () => {
    component.turns.set([{
      message: {
        id: 1,
        content: 'Hello',
        createdAt: '2000-01-02T03:04:00',
      },
      response: {
        id: 2,
        content: 'Hi',
        model: 'gemini-3.1-flash-lite',
      },
    }]);
    fixture.detectChanges();

    expect(fixture.nativeElement.textContent).toContain('2000-01-02 03:04');
    expect(fixture.nativeElement.textContent).toContain('Model: gemini-3.1-flash-lite');
  });
});
