import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Home } from './home';

describe('Home', () => {
  let component: Home;
  let fixture: ComponentFixture<Home>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Home],
    }).compileComponents();

    fixture = TestBed.createComponent(Home);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('displays model providers in a single list', () => {
    const list = fixture.nativeElement.querySelector('.provider-list') as HTMLUListElement;

    expect(list.tagName).toBe('UL');
    expect(list.querySelectorAll('.provider-item')).toHaveLength(2);
    expect(list.querySelectorAll('.provider-card')).toHaveLength(0);
  });
});
