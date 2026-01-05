import React, { useState, useEffect, useRef } from 'react';
import { useNavigate } from 'react-router-dom';
const CountdownButton = ({ initialSeconds, onCompleteMessage }) => {
  const [secondsLeft, setSecondsLeft] = useState(initialSeconds);
  const [isCounting, setIsCounting] = useState(false);
  const [isFinished, setIsFinished] = useState(false);
  const intervalRef = useRef(null); 
   const navigate = useNavigate()
  const handleClick = () => {
    navigate('/about');
  }

  const startCountdown = () => {
    if (!isCounting && !isFinished) {
      setIsCounting(true);
    }
  };

  useEffect(() => {
    if (isCounting && secondsLeft > 0) {
      if (intervalRef.current) {
        clearInterval(intervalRef.current);
      }
      intervalRef.current = setInterval(() => {
        setSecondsLeft(prevSeconds => prevSeconds - 1); // Functional state update.
      }, 1000);
    } else if (secondsLeft === 0 && isCounting) {
      clearInterval(intervalRef.current);
      setIsCounting(false);
      setIsFinished(true);
    }

    return () => {
      if (intervalRef.current) {
        clearInterval(intervalRef.current); // Cleanup interval.
      }
    };
  }, [isCounting, secondsLeft]);

  if (isFinished) {
    return <button disabled className="finished-button">{onCompleteMessage} onClick={handleClick} </button>;
  }

  if (isCounting) {
    return <button disabled className="counting-button">{secondsLeft} seconds left</button>;
  }

  return (
    <button onClick={startCountdown} className="start-button">
      Start {initialSeconds}s Countdown
    </button>
  );
};

export default CountdownButton;
