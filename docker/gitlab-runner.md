1. `docker pull gitlab/gitlab-runner:<version-tag>`

2. `docker run -d --name gitlab-runner --restart always \
-v /srv/gitlab-runner/config:/etc/gitlab-runner \
-v /var/run/docker.sock:/var/run/docker.sock \
gitlab/gitlab-runner:latest`

3. token generálás: gitlab projecten belül Settings -> CI/CD -> Runners -> Project runners -> Create project runner

4. `docker exec -it gitlab-runner gitlab-runner register` (interactive)

(non-interactive)
`sudo gitlab-runner register \
--non-interactive \
--url "https://gitlab.com/" \
--token "$RUNNER_TOKEN" \
--executor "docker" \
--docker-image alpine:latest \
--description "docker-runner"`
