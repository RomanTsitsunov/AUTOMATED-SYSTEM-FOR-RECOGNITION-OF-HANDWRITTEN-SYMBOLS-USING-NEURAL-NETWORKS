import axios from "axios";

export async function test1Loader() {
    const response = await axios.get("http://localhost:8080/test1")
    console.log(response)
    return response.data
}