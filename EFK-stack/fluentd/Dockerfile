FROM fluent/fluentd:v1.16-1
USER root


RUN apk add --update --virtual .build-deps \
        build-base ruby-dev \
 
 && gem install elasticsearch -v 7.17.10 \
 # 3. Тепер ставимо сам плагін (він побачить, що бібліотека вже є, і використає її)
 && gem install fluent-plugin-elasticsearch -v 5.4.3 \
 && gem sources --clear-all \
 && apk del .build-deps \
 && rm -rf /var/cache/apk/* \
           /home/fluent/.gem/ruby/*/cache/*.gem

USER fluent