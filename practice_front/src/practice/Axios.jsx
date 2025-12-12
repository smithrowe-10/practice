import axios from "axios";
import { useState } from "react";


function Axios() {
    const [inputValue, setInputValue] = useState({
        username: "",
        password: "",
        name: "",
        email: "",
    });

    const api = axios.create({
        baseURL: "http://localhost:8080/"
    })

    const inputOnChange = (e) => {
        setInputValue({
            ...inputValue,
            [e.target.name]: e.target.value,
        })
    }

    const createUserOnclick = () => {
        signupRequest();
    }

    const signupRequest = async() => {
        try {
            const response = await api.post("practice/signup", inputValue)
            console.log(response)
        } catch (error) {
            console.log(error)
        }
    }

    return <>
        <input type="text" placeholder="username" name="username" value={inputValue.username} onChange={inputOnChange}/>
        <input type="text" placeholder="password" name="password" value={inputValue.password} onChange={inputOnChange}/>
        <input type="text" placeholder="name" name="name" value={inputValue.name} onChange={inputOnChange}/>
        <input type="text" placeholder="email" name="email" value={inputValue.email} onChange={inputOnChange}/>

        <button onClick={createUserOnclick}>등록</button>
    </>
}

export default Axios;