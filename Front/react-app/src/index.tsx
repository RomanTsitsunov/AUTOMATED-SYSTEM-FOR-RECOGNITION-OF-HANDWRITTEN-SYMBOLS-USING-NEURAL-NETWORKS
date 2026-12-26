import React from 'react';
import ReactDOM from 'react-dom/client';
import './index.css';
import App from './App';
import { createBrowserRouter, RouterProvider } from 'react-router-dom';
import { testLoader } from './loaders/testLoader';
import { Test } from './components/test';
import { Test1 } from './components/test1';
import { test1Loader } from './loaders/test1Loader';
import { test3Loader } from './loaders/test3Loader';
import { test22Loader } from './loaders/test22Loader';
import { test21Loader } from './loaders/test21Loader';
import { Test21 } from './components/test21';
import { Test22 } from './components/test22';
import { Test31 } from './components/test31';
import { Test32 } from './components/test32';

const root = ReactDOM.createRoot(
  document.getElementById('root') as HTMLElement
);

const router = createBrowserRouter([
  {
    path: "/",
    element: < Test />,
    loader: testLoader,
  },
  {
    path: "/test1",
    element: < Test1 />,
    loader: test1Loader,
  },
  {
    path: "/test2",
    children: [
      {
        element: < Test21 />,
        loader: test21Loader,
      },
      {
        element: < Test22 />,
        loader: test22Loader,
      },
    ]
  },
  {
    children: [
      {
        path: "/test31",
        element: < Test31 />,
        loader: test3Loader,
      },
      {
        path: "/test32",
        element: < Test32 />,
        loader: test3Loader,
      },
    ]
  },
]);

root.render(
  <React.StrictMode>
    <RouterProvider router={router} />
  </React.StrictMode>
);
