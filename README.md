TechStore E-Commerce
Descripción del Proyecto:

TechStore E-Commerce es una plataforma de comercio electrónico desarrollada bajo una arquitectura de microservicios utilizando Spring Boot. 
El sistema permite gestionar usuarios, productos, pedidos, pagos y envíos mediante servicios independientes organizados en tres capas:

BFF (Backend For Frontend): Exposición de APIs al cliente.
BS (Business Service): Implementación de reglas y lógica de negocio.
DB (Data Service): Persistencia y acceso a datos mediante Spring Data JPA.

La solución fue desarrollada como parte de la Evaluación Parcial 2, aplicando principios de arquitectura distribuida, 
separación de responsabilidades y comunicación entre microservicios utilizando OpenFeign.

Integrantes:
Yohan Garcia 
Benjamin Canales

Funcionalidades Implementadas:

Usuarios:
Crear usuario
Consultar usuarios
Buscar usuario por ID
Actualizar usuario
Eliminar usuario

Productos:
Crear producto
Consultar productos
Buscar producto por ID
Actualizar producto
Eliminar producto

Pedidos:
Crear pedido
Consultar pedidos
Buscar pedido por ID
Actualizar pedido
Eliminar pedido
Validación de total mayor a cero

Pagos:
Registrar pago
Consultar pagos
Buscar pago por ID
Actualizar pago
Eliminar pago
Validación de monto mayor a cero

Envíos:
Registrar envío
Consultar envíos
Buscar envío por ID
Actualizar envío
Eliminar envío
Validación de dirección obligatoria

Pasos para Ejecutar el Proyecto
1. Clonar el repositorio: https://github.com/YohanGarcia20/TechStore-Ecommerce.git

2. Crear las bases de datos
Ejecutar el script SQL incluido en: techstore.sql

3. Configurar conexión a MySQL
Verificar en cada microservicio DB el archivo: application.properties
Configurando:
spring.datasource.url=jdbc:mysql://localhost:3306/nombre_bd
spring.datasource.username=root
spring.datasource.password=tu_password

4. Levantar los microservicios DB
Iniciar:
ms-usuarios-db
ms-productos-db
ms-pedidos-db
ms-pagos-db
ms-envios-db

5. Levantar los microservicios BS
Iniciar:
ms-usuarios-bs
ms-productos-bs
ms-pedidos-bs
ms-pagos-bs
ms-envios-bs

6. Levantar los microservicios BFF
Iniciar:
ms-usuarios-bff
ms-productos-bff
ms-pedidos-bff
ms-pagos-bff
ms-envios-bff

7. Probar los endpoints
Ejemplo: GET http://localhost:8080/api/usuarios

