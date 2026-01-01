# CustomersServlet

CustomersServlet


---
## init

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## init

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## getServletConfig

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| servletName | string |  |
| servletContext | object |  |
| &ensp;&ensp;&#124;─contextPath | string |  |
| &ensp;&ensp;&#124;─majorVersion | integer |  |
| &ensp;&ensp;&#124;─minorVersion | integer |  |
| &ensp;&ensp;&#124;─effectiveMajorVersion | integer |  |
| &ensp;&ensp;&#124;─effectiveMinorVersion | integer |  |
| &ensp;&ensp;&#124;─servlets | object |  |
| &ensp;&ensp;&#124;─servletNames | object |  |
| &ensp;&ensp;&#124;─serverInfo | string |  |
| &ensp;&ensp;&#124;─initParameterNames | object |  |
| &ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&#124;─attributeNames | object |  |
| &ensp;&ensp;&#124;─attribute | string |  |
| &ensp;&ensp;&#124;─servletContextName | string |  |
| &ensp;&ensp;&#124;─servletRegistrations | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─mappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─runAsRole | string |  |
| &ensp;&ensp;&#124;─filterRegistrations | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─servletNameMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─urlPatternMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─sessionCookieConfig | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─domain | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─path | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─comment | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─httpOnly | boolean |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─secure | boolean |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─maxAge | integer |  |
| &ensp;&ensp;&#124;─sessionTrackingModes | array | COOKIE :COOKIE<br>URL :URL<br>SSL :SSL |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─defaultSessionTrackingModes | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─effectiveSessionTrackingModes | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─jspConfigDescriptor | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─taglibs | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibURI | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibLocation | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─jspPropertyGroups | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─urlPatterns | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─elIgnored | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─pageEncoding | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─scriptingInvalid | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─isXml | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includePreludes | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includeCodas | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─deferredSyntaxAllowedAsLiteral | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─trimDirectiveWhitespaces | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─defaultContentType | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─buffer | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─errorOnUndeclaredNamespace | string |  |
| &ensp;&ensp;&#124;─virtualServerName | string |  |
| &ensp;&ensp;&#124;─sessionTimeout | integer |  |
| &ensp;&ensp;&#124;─requestCharacterEncoding | string |  |
| &ensp;&ensp;&#124;─responseCharacterEncoding | string |  |
| initParameterNames | object |  |




---
## getServletConfig

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| servletName | string |  |
| servletContext | object |  |
| &ensp;&ensp;&#124;─contextPath | string |  |
| &ensp;&ensp;&#124;─majorVersion | integer |  |
| &ensp;&ensp;&#124;─minorVersion | integer |  |
| &ensp;&ensp;&#124;─effectiveMajorVersion | integer |  |
| &ensp;&ensp;&#124;─effectiveMinorVersion | integer |  |
| &ensp;&ensp;&#124;─servlets | object |  |
| &ensp;&ensp;&#124;─servletNames | object |  |
| &ensp;&ensp;&#124;─serverInfo | string |  |
| &ensp;&ensp;&#124;─initParameterNames | object |  |
| &ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&#124;─attributeNames | object |  |
| &ensp;&ensp;&#124;─attribute | string |  |
| &ensp;&ensp;&#124;─servletContextName | string |  |
| &ensp;&ensp;&#124;─servletRegistrations | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─mappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─runAsRole | string |  |
| &ensp;&ensp;&#124;─filterRegistrations | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─servletNameMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─urlPatternMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─sessionCookieConfig | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─domain | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─path | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─comment | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─httpOnly | boolean |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─secure | boolean |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─maxAge | integer |  |
| &ensp;&ensp;&#124;─sessionTrackingModes | array | COOKIE :COOKIE<br>URL :URL<br>SSL :SSL |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─defaultSessionTrackingModes | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─effectiveSessionTrackingModes | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&#124;─jspConfigDescriptor | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─taglibs | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibURI | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibLocation | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─jspPropertyGroups | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─urlPatterns | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─elIgnored | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─pageEncoding | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─scriptingInvalid | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─isXml | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includePreludes | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includeCodas | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─deferredSyntaxAllowedAsLiteral | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─trimDirectiveWhitespaces | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─defaultContentType | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─buffer | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─errorOnUndeclaredNamespace | string |  |
| &ensp;&ensp;&#124;─virtualServerName | string |  |
| &ensp;&ensp;&#124;─sessionTimeout | integer |  |
| &ensp;&ensp;&#124;─requestCharacterEncoding | string |  |
| &ensp;&ensp;&#124;─responseCharacterEncoding | string |  |
| initParameterNames | object |  |




---
## service

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## service

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## service

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## getServletInfo

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | string |  |




---
## getServletInfo

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | string |  |




---
## destroy

**Params:**

Non-Parameter
**Return:**

Non-Return



---
## destroy

**Params:**

Non-Parameter
**Return:**

Non-Return



---
## getServletName

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | string |  |




---
## getServletName

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | string |  |




---
## getServletContext

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| contextPath | string |  |
| majorVersion | integer |  |
| minorVersion | integer |  |
| effectiveMajorVersion | integer |  |
| effectiveMinorVersion | integer |  |
| servlets | object |  |
| servletNames | object |  |
| serverInfo | string |  |
| initParameterNames | object |  |
| initParameter | string |  |
| attributeNames | object |  |
| attribute | string |  |
| servletContextName | string |  |
| servletRegistrations | object |  |
| &ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─mappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─runAsRole | string |  |
| filterRegistrations | object |  |
| &ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─servletNameMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─urlPatternMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| sessionCookieConfig | object |  |
| &ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&#124;─domain | string |  |
| &ensp;&ensp;&#124;─path | string |  |
| &ensp;&ensp;&#124;─comment | string |  |
| &ensp;&ensp;&#124;─httpOnly | boolean |  |
| &ensp;&ensp;&#124;─secure | boolean |  |
| &ensp;&ensp;&#124;─maxAge | integer |  |
| sessionTrackingModes | array | COOKIE :COOKIE<br>URL :URL<br>SSL :SSL |
| &ensp;&ensp;&#124;─ | string |  |
| defaultSessionTrackingModes | array |  |
| &ensp;&ensp;&#124;─ | string |  |
| effectiveSessionTrackingModes | array |  |
| &ensp;&ensp;&#124;─ | string |  |
| jspConfigDescriptor | object |  |
| &ensp;&ensp;&#124;─taglibs | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibURI | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibLocation | string |  |
| &ensp;&ensp;&#124;─jspPropertyGroups | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─urlPatterns | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─elIgnored | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─pageEncoding | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─scriptingInvalid | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─isXml | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includePreludes | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includeCodas | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─deferredSyntaxAllowedAsLiteral | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─trimDirectiveWhitespaces | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─defaultContentType | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─buffer | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─errorOnUndeclaredNamespace | string |  |
| virtualServerName | string |  |
| sessionTimeout | integer |  |
| requestCharacterEncoding | string |  |
| responseCharacterEncoding | string |  |




---
## getServletContext

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| contextPath | string |  |
| majorVersion | integer |  |
| minorVersion | integer |  |
| effectiveMajorVersion | integer |  |
| effectiveMinorVersion | integer |  |
| servlets | object |  |
| servletNames | object |  |
| serverInfo | string |  |
| initParameterNames | object |  |
| initParameter | string |  |
| attributeNames | object |  |
| attribute | string |  |
| servletContextName | string |  |
| servletRegistrations | object |  |
| &ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─mappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─runAsRole | string |  |
| filterRegistrations | object |  |
| &ensp;&ensp;&#124;─key | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─className | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameter | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─initParameters | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─key | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─servletNameMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─urlPatternMappings | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| sessionCookieConfig | object |  |
| &ensp;&ensp;&#124;─name | string |  |
| &ensp;&ensp;&#124;─domain | string |  |
| &ensp;&ensp;&#124;─path | string |  |
| &ensp;&ensp;&#124;─comment | string |  |
| &ensp;&ensp;&#124;─httpOnly | boolean |  |
| &ensp;&ensp;&#124;─secure | boolean |  |
| &ensp;&ensp;&#124;─maxAge | integer |  |
| sessionTrackingModes | array | COOKIE :COOKIE<br>URL :URL<br>SSL :SSL |
| &ensp;&ensp;&#124;─ | string |  |
| defaultSessionTrackingModes | array |  |
| &ensp;&ensp;&#124;─ | string |  |
| effectiveSessionTrackingModes | array |  |
| &ensp;&ensp;&#124;─ | string |  |
| jspConfigDescriptor | object |  |
| &ensp;&ensp;&#124;─taglibs | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibURI | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─taglibLocation | string |  |
| &ensp;&ensp;&#124;─jspPropertyGroups | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─urlPatterns | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─elIgnored | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─pageEncoding | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─scriptingInvalid | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─isXml | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includePreludes | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─includeCodas | array |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─deferredSyntaxAllowedAsLiteral | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─trimDirectiveWhitespaces | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─defaultContentType | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─buffer | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─errorOnUndeclaredNamespace | string |  |
| virtualServerName | string |  |
| sessionTimeout | integer |  |
| requestCharacterEncoding | string |  |
| responseCharacterEncoding | string |  |




---
## getInitParameter

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| name | string |  |

**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | string |  |




---
## getInitParameter

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| s | string |  |

**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | string |  |




---
## getInitParameterNames

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |




---
## getInitParameterNames

**Params:**

Non-Parameter
**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |




---
## init

**Params:**

Non-Parameter
**Return:**

Non-Return



---
## log

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| msg | string |  |

**Return:**

Non-Return



---
## log

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| message | string |  |
| detailMessage | string | Specific details about the Throwable.  For example, for<br>{@code FileNotFoundException}, this contains the name of<br>the file that could not be found. |
| cause | object | The throwable that caused this throwable to get thrown, or null if this<br>throwable was not caused by another throwable, or if the causative<br>throwable is unknown.  If this field is equal to this throwable itself,<br>it indicates that the cause of this throwable has not yet been<br>initialized. |
| &ensp;&ensp;&#124;─detailMessage | string | Specific details about the Throwable.  For example, for<br>{@code FileNotFoundException}, this contains the name of<br>the file that could not be found. |
| &ensp;&ensp;&#124;─cause | object | The throwable that caused this throwable to get thrown, or null if this<br>throwable was not caused by another throwable, or if the causative<br>throwable is unknown.  If this field is equal to this throwable itself,<br>it indicates that the cause of this throwable has not yet been<br>initialized. |
| &ensp;&ensp;&ensp;&ensp;&#124;─detailMessage | string | Specific details about the Throwable.  For example, for<br>{@code FileNotFoundException}, this contains the name of<br>the file that could not be found. |
| &ensp;&ensp;&ensp;&ensp;&#124;─cause | object | The throwable that caused this throwable to get thrown, or null if this<br>throwable was not caused by another throwable, or if the causative<br>throwable is unknown.  If this field is equal to this throwable itself,<br>it indicates that the cause of this throwable has not yet been<br>initialized. |
| &ensp;&ensp;&ensp;&ensp;&#124;─stackTrace | array | The stack trace, as returned by{@link #getStackTrace()}.<br><br>The field is initialized to a zero-length array.  A{@code<br>    * null} value of this field indicates subsequent calls to{@link<br>    * #setStackTrace(StackTraceElement[])} and{@link<br>    * #fillInStackTrace()} will be be no-ops. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─declaringClass | string | Normally initialized by VM (public constructor added in 1.5) |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─methodName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─fileName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─lineNumber | integer |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─suppressedExceptions | array | The list of suppressed exceptions, as returned by{@link<br>    * #getSuppressed()}.  The list is initialized to a zero-element<br>unmodifiable sentinel list.  When a serialized Throwable is<br>read in, if the{@code suppressedExceptions} field points to a<br>zero-element list, the field is reset to the sentinel value. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&#124;─stackTrace | array | The stack trace, as returned by{@link #getStackTrace()}.<br><br>The field is initialized to a zero-length array.  A{@code<br>    * null} value of this field indicates subsequent calls to{@link<br>    * #setStackTrace(StackTraceElement[])} and{@link<br>    * #fillInStackTrace()} will be be no-ops. |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─declaringClass | string | Normally initialized by VM (public constructor added in 1.5) |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─methodName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─fileName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─lineNumber | integer |  |
| &ensp;&ensp;&#124;─suppressedExceptions | array | The list of suppressed exceptions, as returned by{@link<br>    * #getSuppressed()}.  The list is initialized to a zero-element<br>unmodifiable sentinel list.  When a serialized Throwable is<br>read in, if the{@code suppressedExceptions} field points to a<br>zero-element list, the field is reset to the sentinel value. |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─detailMessage | string | Specific details about the Throwable.  For example, for<br>{@code FileNotFoundException}, this contains the name of<br>the file that could not be found. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─cause | object | The throwable that caused this throwable to get thrown, or null if this<br>throwable was not caused by another throwable, or if the causative<br>throwable is unknown.  If this field is equal to this throwable itself,<br>it indicates that the cause of this throwable has not yet been<br>initialized. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─stackTrace | array | The stack trace, as returned by{@link #getStackTrace()}.<br><br>The field is initialized to a zero-length array.  A{@code<br>    * null} value of this field indicates subsequent calls to{@link<br>    * #setStackTrace(StackTraceElement[])} and{@link<br>    * #fillInStackTrace()} will be be no-ops. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─declaringClass | string | Normally initialized by VM (public constructor added in 1.5) |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─methodName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─fileName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─lineNumber | integer |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─suppressedExceptions | array | The list of suppressed exceptions, as returned by{@link<br>    * #getSuppressed()}.  The list is initialized to a zero-element<br>unmodifiable sentinel list.  When a serialized Throwable is<br>read in, if the{@code suppressedExceptions} field points to a<br>zero-element list, the field is reset to the sentinel value. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| stackTrace | array | The stack trace, as returned by{@link #getStackTrace()}.<br><br>The field is initialized to a zero-length array.  A{@code<br>    * null} value of this field indicates subsequent calls to{@link<br>    * #setStackTrace(StackTraceElement[])} and{@link<br>    * #fillInStackTrace()} will be be no-ops. |
| &ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─declaringClass | string | Normally initialized by VM (public constructor added in 1.5) |
| &ensp;&ensp;&ensp;&ensp;&#124;─methodName | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─fileName | string |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─lineNumber | integer |  |
| suppressedExceptions | array | The list of suppressed exceptions, as returned by{@link<br>    * #getSuppressed()}.  The list is initialized to a zero-element<br>unmodifiable sentinel list.  When a serialized Throwable is<br>read in, if the{@code suppressedExceptions} field points to a<br>zero-element list, the field is reset to the sentinel value. |
| &ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─detailMessage | string | Specific details about the Throwable.  For example, for<br>{@code FileNotFoundException}, this contains the name of<br>the file that could not be found. |
| &ensp;&ensp;&ensp;&ensp;&#124;─cause | object | The throwable that caused this throwable to get thrown, or null if this<br>throwable was not caused by another throwable, or if the causative<br>throwable is unknown.  If this field is equal to this throwable itself,<br>it indicates that the cause of this throwable has not yet been<br>initialized. |
| &ensp;&ensp;&ensp;&ensp;&#124;─stackTrace | array | The stack trace, as returned by{@link #getStackTrace()}.<br><br>The field is initialized to a zero-length array.  A{@code<br>    * null} value of this field indicates subsequent calls to{@link<br>    * #setStackTrace(StackTraceElement[])} and{@link<br>    * #fillInStackTrace()} will be be no-ops. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─declaringClass | string | Normally initialized by VM (public constructor added in 1.5) |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─methodName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─fileName | string |  |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─lineNumber | integer |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─suppressedExceptions | array | The list of suppressed exceptions, as returned by{@link<br>    * #getSuppressed()}.  The list is initialized to a zero-element<br>unmodifiable sentinel list.  When a serialized Throwable is<br>read in, if the{@code suppressedExceptions} field points to a<br>zero-element list, the field is reset to the sentinel value. |
| &ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&#124;─ | object |  |

**Return:**

Non-Return



---
## doGet

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## doGet

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## getLastModified

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | integer |  |




---
## doHead

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## doPost

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## doPost

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## doPut

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## doDelete

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## getAllDeclaredMethods

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

| name | type | desc |
| ------------ | ------------ | ------------ |
|  | array |  |
|  | object |  |
| &ensp;&ensp;&#124;─override | boolean | Indicates whether language-level access checks are overridden |
| &ensp;&ensp;&#124;─securityCheckCache | object | For non-public members or members in package-private classes, |
| &ensp;&ensp;&#124;─slot | integer |  |
| &ensp;&ensp;&#124;─name | string | This is guaranteed to be interned by the VM in the 1.4 |
| &ensp;&ensp;&#124;─modifiers | integer |  |
| &ensp;&ensp;&#124;─annotations | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | integer |  |
| &ensp;&ensp;&#124;─parameterAnnotations | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | integer |  |
| &ensp;&ensp;&#124;─annotationDefault | array |  |
| &ensp;&ensp;&ensp;&ensp;&#124;─ | integer |  |
| &ensp;&ensp;&#124;─methodAccessor | object |  |




---
## doOptions

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## doTrace

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## service

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |

**Return:**

Non-Return



---
## maybeSetLastModified

**Params:**

| name | type | desc |
| ------------ | ------------ | ------------ |
| lastModified | integer |  |

**Return:**

Non-Return


