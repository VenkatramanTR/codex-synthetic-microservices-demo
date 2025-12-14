FROM eclipse-temurin:17-jre

# Create directory for H2
RUN mkdir -p /opt/h2
RUN mkdir -p /opt/h2/db

WORKDIR /opt/h2

# Download H2 database jar
ADD https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar h2.jar

# Copy schema and startup script
COPY schema.sql /opt/h2/schema.sql
COPY start-h2.sh /opt/h2/start-h2.sh

# Create the DB file at build time
RUN java -cp /opt/h2/h2.jar org.h2.tools.RunScript \
    -url jdbc:h2:/opt/h2/db/test \
    -user sa -password "" \
    -script /opt/h2/schema.sql || true

RUN dos2unix /opt/h2/start-h2.sh || true
RUN chmod +x /opt/h2/start-h2.sh

EXPOSE 9092 8082

ENTRYPOINT ["sh", "/opt/h2/start-h2.sh"]
