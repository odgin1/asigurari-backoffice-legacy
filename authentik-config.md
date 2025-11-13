# Authentik setup: `asigurari-backend`

1) Open http://localhost:9000, complete initial wizard (admin user, etc.).

2) Create OAuth2/OpenID Provider
    - Directory: Applications → Providers → Create
    - Type: "OAuth2/OpenID Provider"
    - Name: `asigurari-backend-provider`
    - Signing Key: auto-generate
    - Authorization flow: "Implicit / Authorization Code (recommended)"
    - Token flow: allow Authorization Code + Client Credentials (optional)
    - JWKS URL will be exposed at: `http://authentik:9000/application/o/asigurari-backend/jwks/`
    - Issuer (discovered): `http://authentik:9000/application/o/asigurari-backend/`

3) Create Application
    - Applications → Applications → Create
    - Name: `asigurari-backend`
    - Slug: `asigurari-backend`
    - Provider: select `asigurari-backend-provider`
    - Launch URL: http://localhost:8080/
    - Save

4) Create Client
    - In the provider, set:
        - Client Type: "Confidential"
        - Client ID: e.g., `asigurari-backend-client`
        - Client Secret: generate/save
        - Allowed Redirect URIs (for testing Postman):
            - `https://oauth.pstmn.io/v1/callback`
        - Scopes: `openid email profile`
        - Save

5) API (Resource Server) usage
    - Your Spring Boot app validates JWT via:
        - Issuer: `http://authentik:9000/application/o/asigurari-backend/`
        - JWKS: `http://authentik:9000/application/o/asigurari-backend/jwks/`
    - Ensure tokens contain `aud` claim matching provider/client defaults (or disable audience validation on Spring if needed).

6) Getting a token (Postman)
    - Authorization type: OAuth 2.0
    - Auth URL:  `http://localhost:9000/application/o/authorize/`
    - Token URL: `http://localhost:9000/application/o/token/`
    - Client ID/Secret: as above
    - Callback URL: `https://oauth.pstmn.io/v1/callback`
    - Scope: `openid`
    - Grant type: Authorization Code or Client Credentials (for service calls)
