
# Étape 1 : construire le frontend
FROM node:22-alpine AS build

WORKDIR /app

# Installer les dépendances Node.js
COPY package*.json ./
RUN npm ci

# Copier les fichiers nécessaires
COPY build.js ./
COPY frontend/ ./frontend/

# Construire le frontend
RUN npm run build

# Étape 2 : servir le frontend avec Nginx
FROM nginx:alpine

# Copier les fichiers construits
COPY --from=build /app/dist/ /usr/share/nginx/html/

# Endpoint de santé statique du frontend
COPY frontend/actuator/health /usr/share/nginx/html/actuator/health

# Configuration des journaux HTTP JSON
COPY nginx-logging.conf /etc/nginx/conf.d/default.conf

# Vérifier la disponibilité HTTP de Nginx
HEALTHCHECK --interval=10s --timeout=5s --start-period=10s --retries=3 \
    CMD wget -q -O /dev/null http://127.0.0.1/actuator/health || exit 1

# Port HTTP du frontend
EXPOSE 80

# Démarrer Nginx
CMD ["nginx", "-g", "daemon off;"]
