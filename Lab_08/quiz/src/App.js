import { useState, useEffect } from 'react';
import './App.css';
import Quiz from './components/Quiz.js';
import Results from './components/Results.js';

function App() {
  const [page, setPage] = useState('quiz');

  useEffect(() => { document.documentElement.scrollTop = 0; }, [page]);

  return (
    <div className="App">
      <main className="App-main">
        {page === 'quiz' ? (
          <Quiz onFinish={() => setPage('results')} />
        ) : (
          <Results
            onBack={() => setPage('quiz')}
            onRetake={() => setPage('quiz')}
          />
        )}
      </main>
    </div>
  );
}

export default App;