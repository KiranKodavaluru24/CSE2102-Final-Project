import MyState from './MyState';

test('starts with score 0, count 0 and no answers', () => {
    const s = new MyState();
    expect(s.getScore()).toBe(0);
    expect(s.getCount()).toBe(0);
    expect(s.answers).toEqual({});
});

test('setScore and setCount store the values', () => {
    const s = new MyState();
    s.setScore(2);
    s.setCount(3);
    expect(s.getScore()).toBe(2);
    expect(s.getCount()).toBe(3);
});

test('increment adds one to the score', () => {
    const s = new MyState();
    s.increment();
    s.increment();
    expect(s.getScore()).toBe(2);
});

test('zeroScore resets the score and does not crash', () => {
    const s = new MyState();
    s.setScore(5);
    s.zeroScore();
    expect(s.getScore()).toBe(0);
});

test('reset clears answers, score and count', () => {
    const s = new MyState();
    s.answers[1] = { answer: 'Hartford', isCorrect: true };
    s.setScore(1);
    s.setCount(1);
    s.reset();
    expect(s.answers).toEqual({});
    expect(s.getScore()).toBe(0);
    expect(s.getCount()).toBe(0);
});