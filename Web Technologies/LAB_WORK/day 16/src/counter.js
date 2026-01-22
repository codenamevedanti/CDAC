import { useEffect, useState } from "react";

export default function Counter() {
    const [count, setCount] = useState(0);

    useEffect(() => {
        console.log("In UseEffect");
        console.log("Updated Count:", count);
    }, [count]);

    function handler() {
        setCount(prev => {
            const newCount = prev + 1;
            console.log("New Count:", newCount);
            return newCount;
        });
    }

    return (
        <>
            Counter = {count}
            <br />
            <button onClick={handler}>Click me</button>
        </>
    );
}
