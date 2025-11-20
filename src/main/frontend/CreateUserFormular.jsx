import React from 'react';
import 'Styles/style.scss';

export default function CreateUserFormular() {
    return (
        <>
            <h2>User Formular</h2>
            <div id="group-area">
                <div id="name-group">
                    <label htmlFor="name">name</label>
                    <input id="name" name="name" required size="4"/>
                </div>
                <div id="age-group">
                    <label htmlFor="age">age</label>
                    <input id="age" name="age" required size="4"/>
                </div>
                <div id="job-group">
                    <label htmlFor="job">job</label>
                    <input id="job" name="job" required size="4"/>
                </div>
                <button>Speichern</button>
            </div>
        </>
    );
}


