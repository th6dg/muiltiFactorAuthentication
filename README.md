## Security
+ Authentication
+ Authorization
+ Encrypt / Decrypt
+ Rate limiting

## Terminology
+ Authentication
+ Authorization
+ Token (Access Token)
+ Refresh Token

## Core Concepts of Spring Security
+ __Authentication__: Verifies the user's identity.
+ __Authorization__: Determines user permissions and access control.
+ __Password Storage__: Securely manages password encoding and storage.
+ __Servlet Filters__: Manages security filters to control requests.

## Spring Security Features

## Authentication   
Type: in-memory authentication, JDBC authentication, LDAP authentication, and OAuth 2.0 authentication.  
+ HTTP Basic Authentication  
+ JWT (User info + sign)  -> Can not fake
+ Oauth

## Multi-factor Authentication
__Time base One Time Password (TOTP)__  
![Image](https://developer.transmitsecurity.com/50947d23911881745f8eab67fceb0c7a/totp_registration.png)   
Registration
![Image](https://developer.transmitsecurity.com/cfcda00e6f4dd7e5a360ee40c60a3cb9/totp_authentication.png)  
Login  


## Authentication vulnerable
+ Brute-force attack: Guess all {{  USERNAME - PASSWORD  }}
+ Weak credential
+ Bypass 2FA

## Low level design

![Image](https://media.geeksforgeeks.org/wp-content/uploads/20240129170011/Low-Level-Design-(1).png)


1. __Authentication Server__: 
   + __Handling Refresh Token__:   
   Client sends a request for a refresh token.  
   Authentication server validates the client's identity.  
   If valid, a new refresh token is generated and sent to the client.  
   + __Handling Access Token__:  
   Client sends authentication credentials for access token.  
   Authentication server verifies the credentials.  
   If valid, an access token is generated and sent to the client.  


2. __Client__:
   + __Connecting to Authentication Server__:     
   Client establishes a connection to the authentication server.   
   It utilizes the refresh token or authentication credentials to interact.    
   + __Connecting to Resource Server__:   
   Client establishes a connection to the resource server.    
   It uses the access token to request protected resources.    
   + __Using Refresh Token__:    
   Client sends a request for a new access token using the refresh token.   
   Authentication server validates the refresh token.   
   If valid, a new access token is issued to the client.   
   + __Using Access Token__:   
   Client includes the access token in requests to the resource server.   
   Resource server validates the access token.  
   If valid, it grants access to the requested protected resource.

3. __Resource Server__:  
   + Resource server validates the access token.  
   If valid, it provides access to the requested resource.  
   + Client sends a request with an access token to access a protected resource.  

## Service
1. __Authentication Microservice__:  
    Responsible for verifying user credentials during the login process, implementing multi-factor authentication (MFA), and generating authentication tokens. This microservice ensures the security of the authentication process.  
    API:
    + {  /login  }:          Authenticate user credentials.  
    + {  /logout  }:         End user session and revoke authentication tokens.   
    + {  /mfa/:userId  }:    Handle multi-factor authentication.  


2. __Authorization Microservice__:  

    Manages access control and permissions based on user roles. This microservice ensures that authenticated users have the appropriate permissions to access specific resources or perform certain actions.  
    API:
    + {  /grant/:userId/:permission  }:    Grant specific permissions to a user.  
    + {  /revoke/:userId/:permission  }:     Revoke permissions from a user.  
    + {  /check/:userId/:resource  }:       Check user's access to a specific resource.  


## Traditional Layered Structure:

+ __Controller Layer__: Handles HTTP requests and responses.
+ __Service Layer__: Implements business logic.
+ __Repository Layer__: Manages data persistence.
+ __Model Layer__: Defines the application’s data structure.
+ __Config__: Manages application-wide configuration.
+ __Dto__: Facilitates data transfer between layers. 
  
## Security config
Example flow
![Image](https://imgopt.infoq.com/fit-in/3000x4000/filters:quality(85)/filters:no_upscale()/articles/spring-security-flow-diagrams/en/resources/11figure3-1736844060430.jpg)

## Security filter
+ Build-in filer: filters handles authentication, authorization, CSRF protection, session management,...
__Authentication Filter__: Responsible for handling user authentication.  
__Authorization Filter__: Enforces access control policies and checks whether a user is authorized to access a resource.  
__Exception Handling Filter__: Manages exceptions and handles security-related errors.  
__CSRF (Cross-Site Request Forgery) Filter__: Protects against CSRF attacks.  
__Session Management Filter__: Manages user sessions and their associated security contexts.  

+ Custom filter: addFilterBefore, addFilterAfter, addFilterAt.

## Microservice  

![Image](https://thenaivepenguin.wordpress.com/wp-content/uploads/2022/11/labelbkict.drawio-2.png)