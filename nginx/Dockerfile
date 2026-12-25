FROM nginxinc/nginx-unprivileged:alpine

# Copie de la configuration Nginx
COPY nginx/default.conf /etc/nginx/conf.d/default.conf

# Copie des fichiers frontend
COPY index.html script.js style.css /usr/share/nginx/html/

# Port HTTP non privilégié (port d'écoute interne)
EXPOSE 8080
