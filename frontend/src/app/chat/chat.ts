import { HttpClient } from '@angular/common/http';
import { Component, OnInit, inject, signal } from '@angular/core';
import { AuthService } from '../auth/auth';

interface ChatMessage {
  id: number;
  content: string;
  createdAt: string;
}

interface ChatResponse {
  id: number;
  content: string | null;
  model: string;
}

interface Turn {
  message: ChatMessage;
  response: ChatResponse | null;
}

interface MessagesResult {
  turns: Turn[];
}

@Component({
  selector: 'app-chat',
  styleUrl: './chat.scss',
  templateUrl: './chat.html',
})
export class Chat implements OnInit {
  private readonly http = inject(HttpClient);
  readonly turns = signal<Turn[]>([]);
  readonly error = signal<string | null>(null);
  private readonly authService = inject(AuthService);

  ngOnInit(): void {
    const token = this.authService.token();
    
    if (!token) {
      this.error.set('User is not authenticated.');
      return;
    }

    this.http.get<MessagesResult>('/messages', {
      headers: {
        Authorization: `Bearer ${token}`
      }
    }).subscribe({
      next: result => this.turns.set(result.turns),
      error: error => {
        console.error('Could not load messages', error);
        this.error.set('Could not load messages.');
      },
    });
  }
}