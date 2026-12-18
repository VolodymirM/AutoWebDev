import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';
import { AuthService } from '../auth/auth';
import { Connection } from './connection';

describe('Connection', () => {
  let service: Connection;
  let httpTestingController: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(Connection);
    httpTestingController = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpTestingController.verify();
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('sends login credentials to the backend', () => {
    service.postLogin({ username: 'user', password: 'pass' }).subscribe();

    const request = httpTestingController.expectOne('/login');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual({ username: 'user', password: 'pass' });
    request.flush({ type: 'Bearer', token: 'test-token' });
  });

  it('sends messages with the bearer token', () => {
    TestBed.inject(AuthService).login('test-token');
    service.postMessage('hello', 'local').subscribe();

    const request = httpTestingController.expectOne('/messages');
    expect(request.request.method).toBe('POST');
    expect(request.request.headers.get('Authorization')).toBe('Bearer test-token');
    expect(request.request.body).toEqual({ content: 'hello', model: 'local' });
    request.flush({ id: 1, content: 'hi', model: 'local' });
  });
});
