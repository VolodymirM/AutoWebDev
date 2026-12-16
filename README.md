# AutoWebDev

AutoWebDev is an AI-assisted coding application where users submit prompts
and receive responses from hosted LLMs or a locally served, fine-tuned
Qwen2.5-Coder model.

## Project context

AutoWebDev is a university course project focused on **Automating Web Application Development**
(*„Web-aplikacijų kūrimo automatizavimas“*). It explores how hosted and locally
fine-tuned LLMs can support coding workflows and web application development.

## Architecture

```mermaid
flowchart LR
  UI[Angular frontend] --> API[Spring Boot API]
  API --> DB[(PostgreSQL)]
  API --> Gemini[Gemini API]
  API --> Groq[Groq API]
  API --> Local[Local FastAPI model service]
```

## Tech stack

- Frontend: Angular
- Backend: Java, Spring Boot
- Local inference: Python, FastAPI, PyTorch, Transformers, PEFT
- Database: PostgreSQL
- Models/providers: Qwen2.5-Coder-3B-Instruct, Gemini, Groq

# LLM API Providers

 - [Google Gemini API](https://ai.google.dev/gemini-api/docs/pricing)
 - [Groq](https://console.groq.com/docs/rate-limits)

# Training Datasets

 - https://huggingface.co/datasets/ByteDance-Seed/Multi-SWE-bench

# Training repositories

 - https://github.com/pamarthidurgarao/java-angular-web-app
 - https://github.com/cavanosa/tutorial-keycloak-angular-spring-boot
 - https://github.com/sanchit2107/Flight-Management-System
 - https://github.com/JavaInUse/angular7-crud
 - https://github.com/dinesh-more/e-commerce-fullstack_springboot_angular_aws
 - https://github.com/BraianS/fullstack-spring-boot-and-angular-blog
 - https://github.com/adnanrahin/Movie-Application
 - https://github.com/monster0318/fullstack-oauth2-angular-spring-boot-keycloak
 - https://github.com/joedayz/BuildFullStackSpringBootAndAngular
 - https://github.com/xalio-dev/speak-your-mind
 - https://github.com/saber-barhoumi/SpeedyGo-SpringBoot-Angular
 - https://github.com/EmanuelSergio/SpringBoot-Angular-FullStack
 - https://github.com/happylifedev/Microservice-eShop-App
 - https://github.com/RafrafiNawress/Full-stack-Angular-SpringBoot
 - https://github.com/VishalPawar1010/SpringBoot_Angular_FullStackWebApp
 - https://github.com/OliviaBennQ/SpringBoot-Angular-Items-CRUD
 - https://github.com/MPARSURAM99/spring-angular-E-com-app
 - https://github.com/TracVietHustCS/Spring-full-stack
 - https://github.com/mrin9/Angular-SpringBoot-REST-JWT
 - https://github.com/iamtech/SpringBoot-Microservice-Eurka-Zuul
 - https://github.com/mbachmann/angular-20-jwt-auth-starter-standalone
 - https://github.com/AishwaryaGhosh67/JWTTokenAuthentication
 - https://github.com/jiyoonpark05/spring-boot-jwt-authentication
 - https://github.com/thekingsimba/fullstack-Java-Spring-boot-and-angular-app-code-sample
 - https://github.com/elijahbowman/spring-boot-angular-ecommerce-microservices-example
 - https://github.com/deepakbhalla/microservices-springboot-1
 - https://github.com/JFWenisch/elasticsearch-microservice-example