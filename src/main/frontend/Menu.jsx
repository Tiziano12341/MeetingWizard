import React, {useState} from 'react';
import CreateUserFormular from "./CreateUserFormular";

export default function  Menu() {
    const [page, setPage] = useState('home');

    window.appNavigate = (p) => setPage(p);

    return (
        <>
            {page === 'start' && <Start />}
            {page === 'meetings' && <Meetings />}
            {page === 'create-meetings' && <CreateMeetings />}
            {page === 'create-user' && <CreateUserFormular />}
        </>
    );
}

function Start() {
    return <h2>Startseite</h2>;
}

function Meetings() {
    return <h2>Meetings</h2>;
}

