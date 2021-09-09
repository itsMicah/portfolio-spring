tag=${1:-latest}

echo Setting new image version $tag
kubectl set image deployment portfolio-spring portfolio-spring=gcr.io/website-317315/portfolio-spring:$tag