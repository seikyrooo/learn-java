FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /src
COPY . .
RUN for program in */; do \
        javac -Xlint:all -Werror -d "/out/$program" "$program"*.java || exit 1; \
    done

FROM eclipse-temurin:21-jre-alpine
COPY --from=build /out /app
WORKDIR /app
USER nobody
# Nama program dari docker run masuk sebagai $0.
ENTRYPOINT ["sh", "-c", "exec java -cp \"$0\" Main"]
CMD ["academic-services"]
