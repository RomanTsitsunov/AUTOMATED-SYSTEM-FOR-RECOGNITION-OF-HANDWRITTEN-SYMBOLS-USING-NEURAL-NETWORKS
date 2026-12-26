import { useLoaderData } from "react-router-dom";

export function Test32() {
    const props: any = useLoaderData()
    const data2: string = props.data2
    return(
        <div>
            {data2}
        </div>
    )
}