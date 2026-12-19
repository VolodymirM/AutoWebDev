import { DatePipe } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { Component, ElementRef, Injector, OnInit, ViewChild, afterNextRender, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../auth/auth';
import { Connection, Turn } from '../connection/connection';

@Component({
  imports: [DatePipe, FormsModule],
  selector: 'app-chat',
  styleUrl: './chat.scss',
  templateUrl: './chat.html',
})
export class Chat implements OnInit {
  private readonly connection = inject(Connection);
  private readonly authService = inject(AuthService);
  private readonly injector = inject(Injector);
  @ViewChild('messages') private messages?: ElementRef<HTMLDivElement>;

  readonly turns = signal<Turn[]>([]);
  readonly error = signal<string | null>(null);
  readonly pending = signal(false);
  readonly modelOptions = [
    { value: 'local', label: 'Local model' },
    { value: 'gemini-4-hydrogen', label: 'Gemini 4 Hydrogen' },
    { value: 'gemini-3.8-flash', label: 'Gemini 3.8 Flash' },
    { value: 'gemini-3.6-flash', label: 'Gemini 3.6 Flash' },
    { value: 'gemini-3.5-flash-lite', label: 'Gemini 3.5 Flash Lite' },
    { value: 'gemini-3.1-flash-lite', label: 'Gemini 3.1 Flash Lite' },
    { value: 'allam-2-7b', label: 'Allam 2 7B' },
    { value: 'openai/gpt-oss-120b', label: 'OpenAI GPT OSS 120B' },
    { value: 'openai/gpt-oss-20b', label: 'OpenAI GPT OSS 20B' },
    { value: 'qwen/qwen3.8-27b', label: 'Qwen 3.8 27B' },
  ];
  message = '';
  model = 'local';

  get selectedModelLabel(): string {
    return this.modelOptions.find(option => option.value === this.model)?.label ?? this.model;
  }

  selectModel(model: string, picker: HTMLDetailsElement): void {
    this.model = model;
    picker.open = false;
    picker.querySelector('summary')?.focus();
  }

  ngOnInit(): void {
    if (!this.authService.token()) {
      this.error.set('User is not authenticated.');
      return;
    }

    this.loadMessages();
  }

  onSendMessage(): void {
    const content = this.message.trim();
    if (!content || this.pending()) {
      return;
    }

    this.error.set(null);
    this.pending.set(true);
    this.connection.postMessage(content, this.model).subscribe({
      next: response => {
        this.turns.update(turns => [
          ...turns,
          {
            message: {
              id: response.messageId,
              content,
              createdAt: new Date().toISOString(),
            },
            response: {
              id: response.id,
              content: response.content,
              model: response.model,
            },
          },
        ]);
        this.scrollMessagesToBottom();
        this.message = '';
        this.pending.set(false);
      },
      error: (error: HttpErrorResponse) => {
        console.error('Could not send message', error);
        this.error.set('Could not send the message. Check the backend and model service.');
        this.pending.set(false);
      },
    });
  }

  private loadMessages(): void {
    this.connection.getMessages().subscribe({
      next: result => {
        this.turns.set(result.turns);
        this.scrollMessagesToBottom();
        this.pending.set(false);
      },
      error: (error: HttpErrorResponse) => {
        console.error('Could not load messages', error);
        this.error.set(
          error.status === 401
            ? 'Your session has expired. Please log in again.'
            : 'Could not load messages. Check that the backend is running.',
        );
        this.pending.set(false);
      },
    });
  }

  private scrollMessagesToBottom(): void {
    afterNextRender(() => {
      const messages = this.messages?.nativeElement;
      if (messages) {
        messages.scrollTop = messages.scrollHeight;
      }
    }, { injector: this.injector });
  }
}