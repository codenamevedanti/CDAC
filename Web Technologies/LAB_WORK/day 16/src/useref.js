import { useEffect, useRef, useState } from "react";

export default function Reffunc() {
    const x = useRef(20);
    const [y, setY] = useState(100);
    const [s1, setS1] = useState("");

    const handleChange = (e) => {
        x.current++;
        setY((prevY) => prevY + 1);
        setS1(e.target.value);
    };

    return (
        <div>
            <input type="text" onChange={handleChange} />
            <p>
                x = {x.current}
                <br />
                y = {y}
            </p>
        </div>
    );
}
