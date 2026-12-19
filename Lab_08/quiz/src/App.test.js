import { render, screen } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import App from './App';
import my_state from './components/my_state';

// Start every test with a clean model, since my_state is shared.
beforeEach(() => {
  my_state.answers = {};
  my_state.setScore(0);
  my_state.setCount(0);
});

test('renders My Questions', () => {
  render(<App />);
  const linkElement = screen.getByText(/My Questions/i);
  expect(linkElement).toBeInTheDocument();
});

test('renders Capital question', () => {
  render(<App />);
  const linkElement = screen.getByText(/What is the capital of Connecticut?/i);
  expect(linkElement).toBeInTheDocument();
});

test('selects the Hartford radio button', async () => {
  render(<App />);

  const hartfordRadio = screen.getByRole('radio', { name: /Hartford/i });
  await userEvent.click(hartfordRadio);

  expect(hartfordRadio).toBeChecked();
});

test('What type of number is 101?', async () => {
  render(<App />);

  const primeRadio = screen.getByRole('radio', { name: /Prime/i });
  await userEvent.click(primeRadio);

  expect(primeRadio).toBeChecked();
});

test('Done shows the total score out of the 3 questions', async () => {
  // Mock window.alert
  const alertMock = jest.spyOn(window, 'alert').mockImplementation(() => {});

  render(<App />);

  await userEvent.click(screen.getByRole('radio', { name: /^4$/ }));
  await userEvent.click(screen.getByRole('button', { name: /done/i }));

  expect(alertMock).toHaveBeenCalledTimes(1);
  expect(alertMock).toHaveBeenCalledWith('Total score: 1/3');

  alertMock.mockRestore(); // clean up
});

test('changing an answer replaces it and does not inflate the score', async () => {
  const alertMock = jest.spyOn(window, 'alert').mockImplementation(() => {});

  render(<App />);

  await userEvent.click(screen.getByRole('radio', { name: /Stamford/i }));
  await userEvent.click(screen.getByRole('radio', { name: /Hartford/i }));
  await userEvent.click(screen.getByRole('radio', { name: /Hartford/i }));
  await userEvent.click(screen.getByRole('button', { name: /done/i }));

  expect(alertMock).toHaveBeenCalledWith('Total score: 1/3');

  alertMock.mockRestore();
});