import { useLoaderData } from "react-router-dom";

export function Test1() {
    const data: any = useLoaderData()
    return(
        <div>
            {data}
        </div>
    )
}