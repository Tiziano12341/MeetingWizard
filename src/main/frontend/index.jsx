import React from 'react';
import { createRoot } from 'react-dom/client';
import Menu from "./Menu";

const rootElement = document.getElementById('content-area');

const root = createRoot(rootElement);
root.render(<Menu />);
