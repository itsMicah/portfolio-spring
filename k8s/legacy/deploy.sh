tag=${1:-latest}

echo Setting new image version $tag
kubectl set image deployment portfolio-spring portfolio-spring=registry.digitalocean.com/paintscott/portfolio-spring:$tag