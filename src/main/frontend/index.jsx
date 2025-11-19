import React from 'react';
import { createRoot } from 'react-dom/client';
import ContentArea from "./ContentArea";

const rootElement = document.getElementById('content-area');

const root = createRoot(rootElement);
root.render(<ContentArea />);
