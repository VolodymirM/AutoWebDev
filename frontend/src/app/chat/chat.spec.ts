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

  it('displays every model as a separate picker option', () => {
    const options = Array.from(
      (fixture.nativeElement as HTMLElement).querySelectorAll<HTMLButtonElement>('.model-option'),
    ).map(button => button.textContent?.trim());

    expect(options).toHaveLength(10);
    expect(options).toContain('Local model');
    expect(options).toContain('Gemini 4 Hydrogen');
    expect(options).toContain('Qwen 3.8 27B');
  });

  it('updates the selected model and closes the upward-opening picker', () => {
    const picker: HTMLDetailsElement = fixture.nativeElement.querySelector('.model-picker');
    const trigger = picker.querySelector('summary')!;
    trigger.click();
    fixture.detectChanges();

    const option = Array.from(picker.querySelectorAll('.model-option'))
      .find(button => button.textContent?.trim() === 'OpenAI GPT OSS 20B') as HTMLButtonElement;
    option.click();

    expect(component.model).toBe('openai/gpt-oss-20b');
    expect(picker.open).toBe(false);
    expect(document.activeElement).toBe(trigger);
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

  it('scrolls the message list to the bottom after receiving a response', async () => {
    connection.postMessage.mockReturnValue(of({
      userId: 1,
      messageId: 26,
      id: 12,
      model: 'gemini-3.1-flash-lite',
      content: 'Generated response',
    }));
    const messages = fixture.nativeElement.querySelector('.messages') as HTMLDivElement;
    Object.defineProperty(messages, 'scrollHeight', { configurable: true, value: 420 });
    component.message = 'Hello';

    component.onSendMessage();
    fixture.detectChanges();
    await fixture.whenStable();

    expect(messages.scrollTop).toBe(420);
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
