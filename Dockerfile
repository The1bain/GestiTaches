
# Étape 1 : construire l'application
FROM node:22-alpine AS build

WORKDIR /app

COPY package*.json ./
RUN npm ci

COPY build.js ./
COPY frontend/ ./frontend/

RUN npm run build

# Étape 2 : servir l'application avec Nginx
FROM nginx:alpine

COPY --from=build /app/dist/ /usr/share/nginx/html/
COPY frontend/actuator/health /usr/share/nginx/html/actuator/health

# Configuration des journaux JSON
COPY nginx-logging.conf /etc/nginx/conf.d/default.conf

# Healthcheck du service web
HEALTHCHECK --interval=10s --timeout=5s --start-period=10s --retries=3 \
    CMD wget -q -O /dev/null http://127.0.0.1/actuator/health || exit 1

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
