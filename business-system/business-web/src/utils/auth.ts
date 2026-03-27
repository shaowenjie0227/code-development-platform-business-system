const USER_TOKEN_KEY = 'BUSINESS_USER_TOKEN'
const ADMIN_TOKEN_KEY = 'BUSINESS_ADMIN_TOKEN'

export function getToken(loginType: 'USER' | 'ADMIN') {
  return localStorage.getItem(loginType === 'ADMIN' ? ADMIN_TOKEN_KEY : USER_TOKEN_KEY)
}

export function setToken(loginType: 'USER' | 'ADMIN', token: string) {
  localStorage.setItem(loginType === 'ADMIN' ? ADMIN_TOKEN_KEY : USER_TOKEN_KEY, token)
}

export function removeToken(loginType?: 'USER' | 'ADMIN') {
  if (!loginType) {
    localStorage.removeItem(USER_TOKEN_KEY)
    localStorage.removeItem(ADMIN_TOKEN_KEY)
    return
  }
  localStorage.removeItem(loginType === 'ADMIN' ? ADMIN_TOKEN_KEY : USER_TOKEN_KEY)
}
