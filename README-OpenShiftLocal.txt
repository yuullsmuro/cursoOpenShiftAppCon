Proyecto adaptado para OpenShift Local.

Qué cambia:
- Se agregó Aplicacion.java faltante.
- Se corrigió pom.xml para compilar con Java 8 en builds modernos.
- Se agregó Dockerfile multi-stage para compilar desde GitHub.
- El WAR final es ROOT.war para acceder directamente por /aplicacion.
- Si la base de datos no está configurada, la app sigue respondiendo y muestra un mensaje útil.

Variables de entorno para la base de datos:
- MYSQL_HOST
- MYSQL_DB
- MYSQL_USER
- MYSQL_PASSWORD

Despliegue recomendado desde GitHub en OpenShift Local:
1) Subir el contenido de este proyecto a un repo GitHub.
2) Crear o usar un proyecto:
   oc new-project miappcon
3) Desplegar desde Git usando estrategia Docker:
   oc new-app https://github.com/TU_USUARIO/TU_REPO.git --strategy=docker --name=aplicacioncon
4) Exponer el servicio:
   oc expose svc/aplicacioncon
5) Ver la route:
   oc get route
6) Probar la app:
   curl -k https://<route>/aplicacion

Salida esperada sin base de datos configurada:
- Salida GET con BD
- Base de datos no configurada.
- Defina las variables MYSQL_HOST, MYSQL_DB, MYSQL_USER y MYSQL_PASSWORD.

Si luego agregas variables de entorno al Deployment, la app intentará conectarse a MySQL y leer la tabla Personas.
