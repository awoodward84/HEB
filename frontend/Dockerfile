# Stage 1: Build the React application
FROM node:18-alpine AS build
WORKDIR /app
COPY package.json ./
RUN npm install
COPY . ./
# Replace the backend URL with the one from the docker-compose.yml environment variable during the build.
RUN npm run build

# Stage 2: Serve the application with Nginx and custom config
FROM nginx:1.23-alpine
COPY --from=build /app/build /usr/share/nginx/html
# ➡️ Ensure the custom Nginx config is copied last to override the default.
COPY ./nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 3000
CMD ["nginx", "-g", "daemon off;"]