package com.leets.plogging.global.auth;

import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Component
public class CurrentUserIdResolver implements HandlerMethodArgumentResolver {

    private static final String USER_ID_ATTRIBUTE = "currentUserId";

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(CurrentUserId.class)
                && parameter.getParameterType().equals(Long.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest, WebDataBinderFactory binderFactory) {
        Object userId = webRequest.getAttribute(USER_ID_ATTRIBUTE, NativeWebRequest.SCOPE_REQUEST);
        if (userId == null) {
            CurrentUserId annotation = parameter.getParameterAnnotation(CurrentUserId.class);
            if (annotation != null && annotation.required()) {
                throw new PloggingException(ErrorCode.UNAUTHORIZED);
            }
            return null;
        }
        return userId;
    }
}
