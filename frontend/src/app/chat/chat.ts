import { DatePipe } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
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
  readonly turns = signal<Turn[]>([]);
  readonly error = signal<string | null>(null);
  readonly pending = signal(false);
  message = '';
  model = 'local';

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
}