

# Constitution

1. The application is custom made CRM with heavy use of Spring Data JDBC. 
2. There is one to one mapping between user stories and use cases and code.
3. Use cases are grouped in folders inside ./specs/use-cases.
4. User stories are grouped in folders inside ./specs/user-stories.
5. When implementing the code first consult use cases and user stories.
6. First user stories and entity relationships are generated.
7. Then use cases are generated.
8. Finally, the code is generated.
9. Each logical path from use case should be tested.
10. Use cases should have a happy path and one or more alternative paths.
11. Your flow is spec driven development. You should not implement code without first consulting the use cases and user stories.