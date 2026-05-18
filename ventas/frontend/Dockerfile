# ===============================
# Stage 1: Construcción de la app con Node
# ===============================
FROM node:20-alpine AS build

WORKDIR /app

ARG VITE_API_URL
ENV VITE_API_URL=$VITE_API_URL

ARG VITE_PROD_URL
ENV VITE_PROD_URL=$VITE_PROD_URL

# Copiar solo archivos de dependencias primero
COPY package*.json ./
RUN npm ci

# Copiar el resto del código fuente
COPY . .

# Compilar el proyecto (Vite genera la carpeta /dist)
RUN npm run build

# ===============================
# Stage 2: Servir la app con Nginx
# ===============================
FROM nginx:alpine

# Copiar el build generado por Vite
COPY --from=build /app/dist /usr/share/nginx/html

# Copiar configuración personalizada de Nginx
COPY nginx.conf /etc/nginx/conf.d/default.conf

# Exponer puerto 80 (el que usa Nginx por defecto)
EXPOSE 80

# Comando de arranque del contenedor
CMD ["nginx", "-g", "daemon off;"]
