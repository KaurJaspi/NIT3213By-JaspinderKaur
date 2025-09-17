# NIT3213ApiClientClean
Clean, Android app with 3 screens: Login → Dashboard → Details.

## API
- Base: `https://nit3213api.onrender.com/`
- Login: `/{campus}/auth` (POST, JSON `{ "username": "<FirstName>", "password": "<StudentID no s>" }`)
- Dashboard: `/dashboard/{keypass}` (GET)

## How it works
- **LoginActivity** posts to `/{campus}/auth`, then navigates with `keypass` (e.g., `food`).
- **DashboardActivity** gets `/dashboard/{keypass}` and lists entities (summary only).
- **DetailActivity** shows all fields + full description.