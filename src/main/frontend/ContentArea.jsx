import React, {useState} from 'react';

export default function  ContentArea() {
    const [page, setPage] = useState('home');

    window.appNavigate = (p) => setPage(p);

    return (
        <>
            {page === 'start' && <Start />}
            {page === 'meetings' && <Meetings />}
            {page === 'create-meetings' && <CreateMeetings />}
            {page === 'create-user' && <CreateUser />}
        </>
    );
}

function Start() {
    return <h2>Startseite</h2>;
}

function Meetings() {
    return <h2>Meetings</h2>;
}

