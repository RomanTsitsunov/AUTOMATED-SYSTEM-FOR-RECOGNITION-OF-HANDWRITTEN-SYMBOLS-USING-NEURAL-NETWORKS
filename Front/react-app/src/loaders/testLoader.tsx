import axios from "axios";

export async function testLoader() {
    const response = await axios.get("http://localhost:8080/test")
    return response.data
}