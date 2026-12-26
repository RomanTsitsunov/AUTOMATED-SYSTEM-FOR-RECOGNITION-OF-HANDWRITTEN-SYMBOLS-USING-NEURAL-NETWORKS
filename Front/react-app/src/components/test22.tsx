import { useLoaderData } from "react-router-dom";

export function Test22() {
    const data: any = useLoaderData()
    return(
        <div>
            {data}
        </div>
    )
}