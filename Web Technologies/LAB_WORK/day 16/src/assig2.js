import { getAllByDisplayValue } from "@testing-library/dom";
import { useEffect, useState } from "react";

export default function Usehook() {
    let [count, setCount] = useState(0);
    useEffect(() => {

    }, [count]);

    function handler() {
        setCount(count++);
    }

    return (
        <>
            <div>
                <h2>Counter:{count}</h2>
                <br></br>
                <button onClick={handler}>Click Here!</button></div></>
    )
}