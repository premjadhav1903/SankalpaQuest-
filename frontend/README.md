# SankalpaQuest Frontend

React + Vite student-facing UI foundation for the Maharashtra State Board learning platform.

## Included in this first UI milestone
- Responsive student dashboard
- Class 12 Science subject overview
- Previous-year paper library preview
- Study resources page for notes and formula sheets
- Separate admin workspace preview (not secured or connected yet)
- Responsive sidebar and mobile navigation

## Run locally

```bash
npm install
npm run dev
```

## Build

```bash
npm run build
npm run preview
```

## Configuration and current limitations
- This milestone is a frontend UI foundation. It does not yet fetch academic content from the Spring Boot API.
- Paper cards and progress values are illustrative UI placeholders, not verified board content or real student activity.
- Google sign-in is not implemented yet.
- The admin page is explicitly a preview. Do not expose it as a live admin tool until server-side authentication and role authorization are implemented.
- The current backend base URL will be configured in a later integration milestone using `VITE_API_BASE_URL`.

## Deployment
For Netlify, set the publish directory to `dist` and build command to `npm run build`.
