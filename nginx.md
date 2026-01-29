docker run -d \
--name nginx \
-p 80:80 \
-v /home/nginx/nginx.conf:/etc/nginx/nginx.conf:ro \
-v /home/nginx/conf.d:/etc/nginx/conf.d:ro \
-v /home/nginx/logs:/var/log/nginx \
nginx:latest


docker run -d --name nginx -p 8080:80 \
-v /Users/kyuyoung/Desktop/dev/devops/nginx/nginxPractice/src/main/resources/nginx/nginx.conf:/etc/nginx/nginx.conf:ro \
-v /Users/kyuyoung/Desktop/dev/devops/nginx/nginxPractice/src/main/resources/nginx/conf:/etc/nginx/conf.d:ro \
-v /Users/kyuyoung/Desktop/dev/devops/nginx/nginxPractice/src/main/resources/nginx/logs:/var/log/nginx nginx:latest

docker run -d --name nginx -p 8080:80 -v src/main/resources/nginx/nginx.conf:/etc/nginx/nginx.conf:ro -v src/main/resources/nginx/conf:etc/nginx/nginx.conf:ro -v src/main/resources/nginx/logs:/var/log/nginx nginx:latest



