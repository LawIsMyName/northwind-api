
### 1. The repository answers "is this email taken?" Why does the decision to refuse a duplicate belong in the service, and not in the repository or the controller?

The service decides whether to refuse a duplicate because “two users can’t register with the same email” is a business rule.

Putting it in the service makes it apply whenever the registration method is called, whether the request comes from a web controller or another part of the app.

### 2. Your rule runs on POST. What about PUT? Predict first. Then try it: PUT your test candidate (never someone else's) with the email jan@example.com. What happens, and how would you fix it?

If only POST checks for duplicate emails, PUT could let you change your test candidate’s email to jan@example.com even if it’s already taken. If the database enforces unique emails, it will block the update.

To fix it, make the service check whether another candidate already uses the email before saving. If so, return 409 Conflict. This still lets candidates keep their own email when updating other details.

### 3. Why 409 Conflict, and not 400 Bad Request or 500 Internal Server Error?

- 400 Bad Request fits invalid input, like an email missing the @.
- 500 Internal Server Error fits an unexpected server problem. A duplicate email is an expected case the app can handle and explain.
- 409 Conflict fits because jan@example.com is a valid email, but another candidate already uses it. The update conflicts with what’s already in the database.