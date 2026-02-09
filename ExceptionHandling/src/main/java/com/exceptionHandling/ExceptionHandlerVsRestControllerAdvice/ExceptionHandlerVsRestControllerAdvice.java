package com.exceptionHandling.ExceptionHandlerVsRestControllerAdvice;

public class ExceptionHandlerVsRestControllerAdvice {

	public static void main(String[] args) {

/*
		---

		### ⚖️ `@ExceptionHandler` vs `@RestControllerAdvice`

		| Feature                        | `@ExceptionHandler`                                      | `@RestControllerAdvice`                                      |
		|-------------------------------|-----------------------------------------------------------|---------------------------------------------------------------|
		| **Scope**                     | Local to a single controller                             | Global — applies to all controllers                          |
		| **Usage Location**            | Inside a `@RestController` or `@Controller` class        | In a separate class annotated with `@RestControllerAdvice`   |
		| **Purpose**                   | Handle exceptions specific to one controller             | Handle exceptions across the entire application              |
		| **Return Type**               | Can return `ResponseEntity`, view name, or object        | Typically returns JSON (like a REST controller)              |
		| **Annotation Required**       | Only `@ExceptionHandler`                                 | `@RestControllerAdvice` + `@ExceptionHandler`                |
		| **Best For**                  | Controller-specific error handling                       | Centralized, reusable error handling                         |



		### 🧠 When to Use What
		- Use `@ExceptionHandler` **inside a controller** if the exception is **specific to that controller**.
		- Use `@RestControllerAdvice` to **centralize** and **reuse** exception handling logic across your entire REST API.

		Sources: 

		Would you like help setting up a custom error response structure (like with timestamp, status, and message)?

*/
	}

}
