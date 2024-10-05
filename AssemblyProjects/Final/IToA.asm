.386P
.model flat

.data
	
	integerValue	dw		?
	answerBuffer	dd		?
	value			dword	0



.code
_IToA PROC near
		push	ebp
		mov		ebp, esp

		push	edi

		mov		ecx, offset answerBuffer
		add		ecx, 7
		mov		edx, 0
		mov		edi, 10
		mov		eax, [ebp+8]

	_loop:
	
		div		edi

		add		edx, '0'
		mov		[ecx], dl
		dec		ecx
		
		mov		edx, 0
		cmp		eax, 0
		jne		_loop
		inc		ecx
		mov		eax, ecx

		pop		edi
		
		mov		esp, ebp
		pop		ebp
		ret		4


_IToA ENDP
END

	