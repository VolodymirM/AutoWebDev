import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { AuthService } from '../auth/auth';

export interface Credentials {
  username: string;
  password: string;
}

export interface LoginResponse {
  type: string;
  token: string;
}

export interface RegisteredUser {
  id: number;
  username: string;
}

export interface ChatMessage {
  id: number;
  content: string;
  createdAt: string;
}

export interface ChatResponse {
  id: number;
  content: string | null;
  model: string;
}

export interface PostedMessageResponse extends ChatResponse {
  userId: number;
  messageId: number;
}

export interface Turn {
  message: ChatMessage;
  response: ChatResponse | null;
}

export interface MessagesResult {
  turns: Turn[];
}

@Injectable({ providedIn: 'root' })
export class Connection {
  private readonly http = inject(HttpClient);
  private readonly authService = inject(AuthService);

  postLogin(data: Credentials): Observable<LoginResponse> {
    return this.http.post<LoginResponse>('/login', data);
  }

  postRegistration(data: Credentials): Observable<RegisteredUser> {
    return this.http.post<RegisteredUser>('/register', data);
  }

  getMessages(): Observable<MessagesResult> {
    return this.http.get<MessagesResult>('/messages', {
      headers: this.authorizationHeaders(),
    });
  }

  postMessage(content: string, model: string): Observable<PostedMessageResponse> {
    return this.http.post<PostedMessageResponse>(
      '/messages',
      { content, model },
      { headers: this.authorizationHeaders() },
    );
  }

  private authorizationHeaders(): HttpHeaders {
    const token = this.authService.token();
    if (!token) {
      throw new Error('User is not authenticated.');
    }

    return new HttpHeaders({ Authorization: `Bearer ${token}` });
  }
}
