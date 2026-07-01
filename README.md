# 🛠️ Eva3-fullrepar - Sistema de Microservicios Backend

Bienvenido al repositorio oficial del backend para **Eva3-fullrepar**. Este sistema implementa una arquitectura moderna orientada a microservicios y acoplada mediante el patrón **BFF (Backend For Frontend)**, optimizando la comunicación, el flujo de datos transaccionales y la seguridad centralizada para toda la plataforma.

---

## 📐 Arquitectura y Flujo del Sistema

El ecosistema está diseñado bajo el principio de responsabilidad única, distribuyendo las tareas de negocio en componentes desacoplados que interactúan a través de peticiones REST.

```text
               ┌───────────────────────┐
               │    Cliente / Frontend │
               └───────────┬───────────┘
                           │ (HTTP / JSON)
                           ▼
               ┌───────────────────────┐
               │      bff-gateway      │ ➔ Puerto: 8080 (Filtro JWT)
               └─────┬─────┬─────┬─────┘
                     │     │     │
       ┌─────────────┘     │     └─────────────┐
       ▼                   ▼                   ▼
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│   ms-auth   │     │ms-inventory │     │   ms-sale   │
│ Puerto: 8081│     │ Puerto: 8082│     │ Puerto: 8083│
└─────────────┘     └─────────────┘     └─────────────┘

🔁 Ciclo de Vida de una Petición
Punto de Entrada: El cliente realiza una solicitud HTTP dirigida exclusivamente al bff-gateway.

Filtro de Seguridad: El Gateway intercepta la petición, verifica y valida la integridad del token JWT mediante su lógica de filtrado.

Enrutamiento Inteligente: Si las credenciales son válidas, la solicitud es redirigida internamente hacia el microservicio correspondiente (ms-auth, ms-inventory o ms-sale) para procesar la lógica de negocio.

📦 Detalle de los Módulos
🛡️ 1. bff-gateway
Puerto de Escucha: 8080

Rol Principal: Actúa como API Gateway y fachada unificada para el cliente.

Componentes Clave:

AuthenticationFilter.java: Filtro encargado de la seguridad perimetral del sistema.

application.yml: Configuración de rutas dinámicas de los servicios.

🔑 2. ms-auth (Autenticación)
Puerto de Escucha: 8081

Rol Principal: Gestión de ciclo de vida de sesiones y emisión de credenciales seguras.

Componentes Clave:

AuthController.java: Controlador que expone los endpoints de login y registro.

JwtService.java: Servicio especializado en firmar, emitir y validar tokens JSON Web Tokens.

LoginRequest.java: DTO para la captura estructurada de credenciales de usuario.

📦 3. ms-inventory (Inventario)
Puerto de Escucha: 8082

Rol Principal: Administración centralizada del catálogo de productos y existencias.

Componentes Clave:

ProductController.java: Endpoints para las operaciones CRUD del inventario.

ProductService.java: Capa que encapsula las reglas de negocio asociadas al stock.

ProductRepository.java: Interfaz encargada de la persistencia y comunicación con la base de datos.

ProductEntity.java & ProductDTO.java: Mapeo del modelo relacional y desacoplamiento de datos de transferencia.

💰 4. ms-sale (Ventas)
Puerto de Escucha: 8083

Rol Principal: Procesamiento de órdenes de compra y registro transaccional.

Componentes Clave:

SaleController.java: Receptor de intenciones de transacciones.

SaleService.java: Orquestador de la lógica comercial de ventas.

SaleEntity.java: Modelo relacional para persistir los registros históricos de transacciones.

SaleRequestDTO.java & SaleResponseDTO.java: Estructuras encargadas de validar y formatear los datos de entrada/salida.

🛠️ Stack Tecnológico
Lenguaje de Programación: Java 25 LTS

Framework Base: Spring Boot 3.x

Gestor de Proyectos y Dependencias: Gradle

Mecanismo de Seguridad: JSON Web Tokens (JWT)

Formato de Intercambio: JSON (JavaScript Object Notation)

⚙️ Despliegue y Ejecución en Entorno Local
Requisitos Previos
Java Development Kit (JDK) versión 25 instalado y configurado en las variables de entorno.

Permisos de ejecución en la terminal para interactuar con Gradle Wrapper (gradlew).

Comandos de Ejecución
Cada microservicio opera de forma autónoma. Para levantar el backend completo, se debe abrir una terminal por cada subcarpeta de módulo y ejecutar el comando correspondiente a su sistema operativo:

Bash
# Para entornos basados en Windows (PowerShell / CMD)
.\gradlew.bat bootRun

# Para entornos basados en Linux / macOS
./gradlew bootRun
💡 Orden Recomendado de Inicialización: Levantar primero los servicios de respaldo (ms-auth, ms-inventory, ms-sale) y finalmente el componente de control de tráfico (bff-gateway).

🧪 Suite de Pruebas Integrada (client.http)
En la raíz de este proyecto se incluye el archivo client.http. Esta herramienta permite realizar pruebas directamente desde el entorno de desarrollo utilizando la extensión REST Client en Visual Studio Code. Es una alternativa ligera y automatizada para testear todos los endpoints y flujos de autenticación sin requerir software externo como Postman o Swager.
