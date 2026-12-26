import axios from "axios";

export async function test21Loader() {
    const response = await axios.get("http://localhost:8080/test21")
    return response.data
}