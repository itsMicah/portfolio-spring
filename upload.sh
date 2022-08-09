tag=$1

echo Creating Github tag
git tag $tag

echo Pushing Github tag
git push origin $tag

echo Building image portfolio-spring:$tag
docker build --no-cache -t portfolio-spring:$tag .

echo Tagging image portfolio-spring:$tag
docker tag portfolio-spring:$tag registry.digitalocean.com/paintscott/portfolio-spring:$tag

echo Pushing image
docker push registry.digitalocean.com/paintscott/portfolio-spring:$tag