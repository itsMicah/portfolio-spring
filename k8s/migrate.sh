# $instance should be the "Instance connection name" for your Google CloudSQL Instance.
# You can find this on the Overview tab for your particular instance in the Google Cloud Platform console.
instance="website-317315:us-east1:website-sql";

# $user should be the username that you want to use to connect with $instance
#user="root";

# $password should be the password for $user on $instance
#password="password";

#flyway:migrate -Dinstance=$instance -Duser=$DB_USER -Dpassword=$DB_PASS;

flyway -configFiles="my.conf" migrate