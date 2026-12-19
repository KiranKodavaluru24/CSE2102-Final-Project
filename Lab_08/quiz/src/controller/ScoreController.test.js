import ScoreController from './ScoreController';
import questions from '../model/basic_questions.json';

test('starts at 0 of 0 with nothing selected', () => {
    const c = new ScoreController(questions);
    expect(c.getScore()).toBe(0);
    expect(c.getCount()).toBe(0);
    expect(c.getTotal()).toBe(3);
    expect(c.getSelected(1)).toBeNull();
});

test('a correct answer scores 1 of 1', () => {
    const c = new ScoreController(questions);
    c.selectAnswer(1, 'Hartford');
    expect(c.getScore()).toBe(1);
    expect(c.getCount()).toBe(1);
    expect(c.getSelected(1)).toBe('Hartford');
});

test('a wrong answer scores 0 of 1', () => {
    const c = new ScoreController(questions);
    c.selectAnswer(1, 'Stamford');
    expect(c.getScore()).toBe(0);
    expect(c.getCount()).toBe(1);
});

test('clicking the same question five times still counts once', () => {
    const c = new ScoreController(questions);
    for (let i = 0; i < 5; i++) {
        c.selectAnswer(1, 'Hartford');
    }
    expect(c.getScore()).toBe(1);
    expect(c.getCount()).toBe(1);
});

test('changing a wrong answer to a right one replaces it', () => {
    const c = new ScoreController(questions);
    c.selectAnswer(1, 'Stamford');
    c.selectAnswer(1, 'Hartford');
    expect(c.getScore()).toBe(1);
    expect(c.getCount()).toBe(1);
    expect(c.getSelected(1)).toBe('Hartford');
});

test('changing a right answer to a wrong one lowers the score', () => {
    const c = new ScoreController(questions);
    c.selectAnswer(1, 'Hartford');
    c.selectAnswer(1, 'Storrs');
    expect(c.getScore()).toBe(0);
    expect(c.getCount()).toBe(1);
});

test('two right and one wrong gives 2 of 3', () => {
    const c = new ScoreController(questions);
    c.selectAnswer(1, 'Hartford');
    c.selectAnswer(2, '4');
    c.selectAnswer(3, 'composite');
    expect(c.getScore()).toBe(2);
    expect(c.getCount()).toBe(3);
});

test('the score can never go above the number of questions', () => {
    const c = new ScoreController(questions);
    for (let i = 0; i < 4; i++) {
        c.selectAnswer(1, 'Hartford');
        c.selectAnswer(2, '4');
        c.selectAnswer(3, 'prime');
    }
    expect(c.getScore()).toBe(3);
    expect(c.getCount()).toBe(3);
});

test('percent is 0 before any answer, then rounds correctly', () => {
    const c = new ScoreController(questions);
    expect(c.getPercent()).toBe(0);
    c.selectAnswer(1, 'Hartford');
    c.selectAnswer(2, '4');
    expect(c.getPercent()).toBe(67);
});

test('feedback matches the score', () => {
    const c = new ScoreController(questions);
    expect(c.getFeedback()).toBe('Keep practicing!');
    c.selectAnswer(1, 'Hartford');
    expect(c.getFeedback()).toBe('Not bad. Give it another try.');
    c.selectAnswer(2, '4');
    expect(c.getFeedback()).toBe('Great job!');
    c.selectAnswer(3, 'prime');
    expect(c.getFeedback()).toBe('Perfect!');
});

test('reset clears everything so the quiz can start over', () => {
    const c = new ScoreController(questions);
    c.selectAnswer(1, 'Hartford');
    c.selectAnswer(2, '4');
    c.reset();
    expect(c.getScore()).toBe(0);
    expect(c.getCount()).toBe(0);
    expect(c.getSelected(1)).toBeNull();
});