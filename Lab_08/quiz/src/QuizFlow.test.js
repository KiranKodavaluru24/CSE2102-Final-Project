import { render, screen } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import App from './App';
import my_state from './components/my_state';

beforeEach(() => {
  my_state.reset();
  jest.spyOn(window, 'alert').mockImplementation(() => {});
});

afterEach(() => {
  jest.restoreAllMocks();
});

async function answerAll(capital, root, kind) {
  await userEvent.click(screen.getByRole('radio', { name: capital }));
  await userEvent.click(screen.getByRole('radio', { name: root }));
  await userEvent.click(screen.getByRole('radio', { name: kind }));
}

test('all correct answers lead to a perfect results page', async () => {
  render(<App />);
  await answerAll(/Hartford/i, /^4$/, /^prime$/i);
  await userEvent.click(screen.getByRole('button', { name: /done/i }));

  expect(screen.getByText('3 / 3 (100%)')).toBeInTheDocument();
  expect(screen.getByText('Perfect!')).toBeInTheDocument();
});

test('a wrong answer shows up in the review', async () => {
  render(<App />);
  await answerAll(/Stamford/i, /^4$/, /^prime$/i);
  await userEvent.click(screen.getByRole('button', { name: /done/i }));

  expect(screen.getByText('2 / 3 (67%)')).toBeInTheDocument();
  expect(screen.getByText(/Your answer: Stamford/)).toBeInTheDocument();
  expect(screen.getByText(/Correct answer: Hartford/)).toBeInTheDocument();
});

test('unanswered questions are marked on the results page', async () => {
  render(<App />);
  await userEvent.click(screen.getByRole('button', { name: /done/i }));

  expect(screen.getByText('0 / 3 (0%)')).toBeInTheDocument();
  expect(screen.getAllByText(/Not answered/)).toHaveLength(3);
});

test('Back to quiz keeps the answers selected', async () => {
  render(<App />);
  await userEvent.click(screen.getByRole('radio', { name: /Hartford/i }));
  await userEvent.click(screen.getByRole('button', { name: /done/i }));
  await userEvent.click(screen.getByRole('button', { name: /back to quiz/i }));

  expect(screen.getByRole('radio', { name: /Hartford/i })).toBeChecked();
});

test('Retake quiz clears the answers and the score', async () => {
  render(<App />);
  await userEvent.click(screen.getByRole('radio', { name: /Hartford/i }));
  await userEvent.click(screen.getByRole('button', { name: /done/i }));
  await userEvent.click(screen.getByRole('button', { name: /retake quiz/i }));

  expect(screen.getByRole('radio', { name: /Hartford/i })).not.toBeChecked();

  await userEvent.click(screen.getByRole('button', { name: /done/i }));
  expect(screen.getByText('0 / 3 (0%)')).toBeInTheDocument();
});