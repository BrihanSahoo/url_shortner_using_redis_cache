import hashlib
import base64

def unique_shortcode_generation(text:str):
    digest = hashlib.sha256(text.encode()).digest()
    return base64.urlsafe_b64encode(digest).decode()[:5]